import APIClient from "./api-client";

export interface LoginRequest {
  username: string;
  password: string;
}

const apiClient = new APIClient<void>("/login");

class AuthService {
  login = (credentials: LoginRequest) =>
    apiClient.post<LoginRequest, void>(credentials);
}

export default new AuthService();
