from twisted.internet import reactor, protocol
import json

class ClientProtocol(protocol.Protocol):

    def __init__(self, factory):
        self.factory = factory
        self.actions = {
            "text": self.handle_text,
            "save-session": self.handle_save_session,
        }

    def connectionMade(self):
        print("Connected to server!")

        self.transport.write(json.dumps({"url": "/connect/matchmaking", "args": {"character_id": "fred"}}).encode())
   

    def handle_text(self, args):
        message = args.get("message")
        print("Server:", message)

    def handle_save_session(self, args):
        session_uuid = args.get("uuid")
        print("Session saved with UUID:", session_uuid)

        with open("python_server/res/session.txt", "w") as f:
            f.write(session_uuid)

        


    def dataReceived(self, data):
       
        datas = json.loads(data.decode())

        response, args = datas.get("response"), datas.get("args")

        action_func = self.actions.get(response)
        if action_func:
            action_func(args)
        else:
            print("Unknown response:", response)

        



class ClientFactory(protocol.ClientFactory):

    protocol = ClientProtocol

    def buildProtocol(self, addr):
        return self.protocol(self)

    def clientConnectionFailed(self, connector, reason):
        print("Connection failed:", reason.getErrorMessage())
        reactor.stop()

    def clientConnectionLost(self, connector, reason):
        print("Connection lost", reason.getErrorMessage())
        reactor.stop()


reactor.connectTCP("127.0.0.1", 7777, ClientFactory())

reactor.run()