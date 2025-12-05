import {Client} from "@stomp/stompjs";
import {getToken} from "../shared/js/auth.js";

class ArenaSocket {

    _client;
    _isFindingMatch = false;
    _gameFoundHandlers = new Set();

    constructor() {
        this._client = new Client({
            brokerURL: "ws://localhost:8082/ws",
            connectHeaders: {
                "Authorization": "Bearer " + getToken()
            },
            debug: (str) => console.warn(str),
            reconnectDelay: 5000,
            heartbeatIncoming: 4000,
            heartbeatOutgoing: 4000,
        });

        // Use arrow functions so "this" is ArenaSocket, not Client
        this._client.onConnect = (frame) => {
            console.log("STOMP connected", frame);

            this._client.subscribe("/user/topic/arena/queue-joined", (message) => {
                console.log("Queue joined:", message.body);
            });

            this._client.subscribe("/user/topic/arena/queue-left", (message) => {
                console.log("Queue left:", message.body);
                this._isFindingMatch = false;
            });

            this._client.subscribe("/user/topic/arena/game-found", (message) => {
                const payload = JSON.parse(message.body);
                console.log("Game found:", payload);
                this._isFindingMatch = false;
                this._gameFoundHandlers.forEach(handler => handler(payload));
            });
        };

        this._client.onStompError = (frame) => {
            console.error("STOMP error:", frame.headers["message"], frame.body);
        };

        this._client.onDisconnect = async (frame) => {
            console.log("STOMP disconnected:", frame);
        }
    }

    async connect() {
        if (this._client.connected) return;
        await this._client.activate();
        await this._waitForConnection();

    }

    async _waitForConnection() {
        await new Promise(resolve => {
            const checkConnection = () => {
                if (this._client.connected) {
                    resolve();
                } else {
                    setTimeout(checkConnection, 100);
                }
            }
            checkConnection();
        });
    }

    async disconnect() {
        await this._client.deactivate();
    }

    async findMatch() {
        await this.connect();
        if (this._isFindingMatch) return;

        if (!this._client.connected) {
            console.warn("Not connected to STOMP yet; cannot send find-match");
            return;
        }

        this._isFindingMatch = true;

        this._client.publish({
            destination: "/app/arena/join-queue"
        });
    }

    async leaveFindMatchQueue() {
        await this.connect();

        this._client.publish({
            destination: "/app/arena/leave-queue"
        });
    }

    onGameFound(callback) {
        this._gameFoundHandlers.add(callback);
    }
}

export const arenaSocket = new ArenaSocket();