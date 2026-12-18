import { useQuery } from "@tanstack/react-query";
import APIClient from "../../services/api-client";
import ms from "ms";

const apiClient = new APIClient<void>("/auth");

const useAuth = (): { isAuthenticated: boolean; isLoading: boolean } => {
  const authCheckFn = (): Promise<void> => apiClient.fetch<void>("/me");

  const authMe = useQuery({
    queryKey: ["auth", "me"],
    queryFn: authCheckFn,
    staleTime: ms("1h"),
    retry: false,
  });

  return { isAuthenticated: authMe.isSuccess, isLoading: authMe.isLoading };
};

export default useAuth;
