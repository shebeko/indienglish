import ms from "ms";
import { useQuery } from "@tanstack/react-query";
import type { QuizSessionResults } from "../../dto/session/QuizSessionResults";
import quizSessionClient from "../../services/quiz-session-client";

const useQuizSessionResults = (uuid: string) =>
  useQuery({
    queryKey: ["quiz-session-results", uuid],
    queryFn: () =>
      quizSessionClient.fetch<QuizSessionResults>(`/${uuid}/results`),
    enabled: Boolean(uuid),
    staleTime: ms("1m"),
  });

export default useQuizSessionResults;
