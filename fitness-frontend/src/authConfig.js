export const authConfig = {
  clientId: "client1",
  authorizationEndpoint: "http://192.168.50.110:8888/realms/fitness-app-test1/protocol/openid-connect/auth",
  tokenEndpoint: "http://192.168.50.110:8888/realms/fitness-app-test1/protocol/openid-connect/token",
  redirectUri: "http://localhost:5173",
  scope: "openid profile roles email offline_access",

  onRefreshTokenExpire: (event) => event.logIn(),
};
