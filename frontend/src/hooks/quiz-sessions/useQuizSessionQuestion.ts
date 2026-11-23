import { useQuery } from "@tanstack/react-query";
import ms from "ms";
import type { QuizSessionQuestion } from "../../entities/QuizSessionQuestion";
import quizSessionClient from "../../services/quiz-session-client";

interface QuizSessionQuestionQuery {
  sessionUuid: string;
  position: number;
  enabled?: boolean;
}

const useQuizSessionQuestion = (query: QuizSessionQuestionQuery) => {
  const fetchQuestion = () =>
    quizSessionClient.fetch<QuizSessionQuestion>(
      `/${query.sessionUuid}/quizzes`,
      {
        params: {
          position: query.position,
        },
      },
    );

  return useQuery({
    queryKey: ["quiz-session-question", query.sessionUuid, query.position],
    queryFn: fetchQuestion,
    staleTime: ms("5m"),
    enabled: query.enabled ?? true,
  });
};

export default useQuizSessionQuestion;
