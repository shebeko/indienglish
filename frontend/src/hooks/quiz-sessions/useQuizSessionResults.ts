import ms from "ms";
import { useQuery } from "@tanstack/react-query";
import type { QuizSessionResults } from "../../dto/session/QuizSessionResults";
import quizSessionClient from "../../services/quiz-session-client";

const useQuizSessionResults = (uuid: string, enabled: boolean) =>
  useQuery({
    queryKey: ["quiz-session-results", uuid],
    queryFn: () =>
      quizSessionClient.fetch<QuizSessionResults>(`/${uuid}/results`),
    enabled,
    staleTime: ms("1m"),
  });

export default useQuizSessionResults;
