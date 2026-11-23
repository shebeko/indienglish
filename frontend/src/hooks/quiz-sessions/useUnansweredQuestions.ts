import quizSessionClient from "../../services/quiz-session-client";
import { useQuery } from "@tanstack/react-query";

interface UnansweredResponse {
  unansweredPositions: number[];
}

const useUnansweredQuestions = (uuid: string) =>
  useQuery({
    queryKey: ["quiz-session-unanswered", uuid],
    queryFn: () =>
      quizSessionClient.fetch<UnansweredResponse>(`/${uuid}/unanswered`),
    enabled: false,
  });

export default useUnansweredQuestions;
