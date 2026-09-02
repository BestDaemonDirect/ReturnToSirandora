from twisted.internet import protocol
import json



class TcpRequest:
    def __init__(self, protocol: protocol.Protocol):
        self.protocol = protocol


    def response(self, response_type: str, args: dict):
        self.protocol.transport.write(json.dumps({"response": response_type, "args": args}).encode())

    def disconnectClient(self):
        self.protocol.transport.loseConnection()