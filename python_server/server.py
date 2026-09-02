from twisted.internet import reactor, protocol
from twisted.internet.task import LoopingCall
import uuid
import json

from requests import TcpRequest

SERVER_VERSION = "1.0.5"  
DT = 1 / 30


class CharacterImitation:
    def __init__(self, chr_type):
        self.chr_type = chr_type

    def __repr__(self):
        return f"CharacterImitation({self.chr_type})"
    

# Client sends
# {"url": "/connect", "args": {"version": "1.0.5"}}


# Server sends
# {"response": "text", "args": {"message": "Connected successfully!"}}

FRED = CharacterImitation("KILLER")
LOU = CharacterImitation("SURVIVAL")
HANK = CharacterImitation("PROTECTOR")

CHARACTERS = {
    "fred": FRED,
    "lou": LOU,
    "hank": HANK
}


class ServerProtocol(protocol.Protocol):
    def __init__(self, factory):
        self.factory = factory
        self.request = TcpRequest(self)
        self.actions = {
            "/connect": self.handle_connect,
            "/connect/matchmaking": self.handle_connect_matchmaking,
        }


    def handle_connect(self, args):
        client_version = args.get("version")
        client_session = args.get("session")

        if client_version != SERVER_VERSION:
            self.request.response("text", {"message": "Version mismatch"})
            self.request.disconnectClient()
            return

        if client_session and client_session in self.factory.sessions:
            session = self.factory.sessions[client_session]
            self.request.response("text", {"message": f"Hello {session['name']}"})
            return

        new_session = str(uuid.uuid4())
        self.factory.sessions[new_session] = {
            "name": f"player-{new_session[:8]}"
        }

        self.request.response("save-session", {"uuid": new_session})    


    def handle_game_start(self, args):
        print("Game started")
        self.request.response("text", {"message": "Game started!"})


    def handle_connect_matchmaking(self, args):
        character_id = args.get("character_id")

        character = CHARACTERS.get(character_id)

        self.factory.players[uuid.uuid4()] = {
            "character": character,
            "protocol": self
        }



    

    def dataReceived(self, data):
        print(self.factory.players)
        datas = json.loads(data.decode())

        url, args = datas.get("url"), datas.get("args")

        action_func = self.actions.get(url)

        if action_func:
            action_func(args)
        else:       
            self.request.response("text", {"message": "404 Not Found"})



    def connectionMade(self):
        self.address = self.transport.getPeer()
        print(f"Клиент подключился: {self.address}")

    def connectionLost(self, reason):
        print(f"Клиент отключился: {self.address}")




class ServerFactory(protocol.Factory):
    protocol = ServerProtocol

    def __init__(self):
        self.sessions = {}
        self.players = {}

        self.last_count = 0

        self.match_making_loop = LoopingCall(self.check_matchmaking)
        self.match_making_loop.start(DT)


    def check_matchmaking(self):
        count = len(self.players)


        if count != self.last_count:
            self.last_count = count

            for player in self.players.values():
                player["protocol"].request.response(
                    "text",
                    {"message": f"Players found: {count}/3"}
                )


            



        

    def buildProtocol(self, addr):
        protocol = ServerProtocol(self)
        return protocol



print("WORKING")
reactor.listenTCP(7777, ServerFactory(), interface="0.0.0.0")
reactor.run()