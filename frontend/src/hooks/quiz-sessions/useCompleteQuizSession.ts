import type { CompleteQuizSessionRequest } from "../../services/completeQuizSession";
import completeQuizSession from "../../services/completeQuizSession";
import { useMutation } from "@tanstack/react-query";

const useCompleteQuizSession = (sessionUuid: string) => {
  return useMutation({
    mutationFn: (data: CompleteQuizSessionRequest) =>
      completeQuizSession(sessionUuid, data),
  });
};

export default useCompleteQuizSession;
