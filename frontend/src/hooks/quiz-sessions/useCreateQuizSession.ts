import createQuizSession from "../../services/createQuizSession";
import type { CreateQuizSessionResponse } from "../../dto/session/CreateQuizSessionResponse";
import { useMutation } from "@tanstack/react-query";

const useCreateQuizSession = (
  onSuccess: (session: CreateQuizSessionResponse) => void,
) =>
  useMutation({
    mutationFn: createQuizSession,
    onSuccess,
  });

export default useCreateQuizSession;
