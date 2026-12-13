import createQuizSession from "../../services/createQuizSession";
import type { CreateQuizSessionResponse } from "../../dto/session/CreateQuizSessionResponse";
import { useMutation } from "@tanstack/react-query";

const useCreateQuizSession = (
  onSuccess: (session: CreateQuizSessionResponse) => void,
  onError: (error: Error) => void,
) =>
  useMutation({
    mutationFn: createQuizSession,
    onSuccess,
    onError,
  });

export default useCreateQuizSession;
