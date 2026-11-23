import { useMutation } from "@tanstack/react-query";
import authService from "../../services/authService";

const useLogin = (onSuccess: () => void, onError: (error: Error) => void) =>
  useMutation({
    mutationFn: authService.login,
    onSuccess,
    onError,
  });

export default useLogin;
