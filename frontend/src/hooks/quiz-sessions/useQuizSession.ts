import { useQuery } from "@tanstack/react-query";
import APIClient from "../../services/api-client";
import ms from "ms";

export interface QuizSessionSummary {
  uuid: string;
  questionCount: number;
  status: "IN_PROGRESS" | "COMPLETED" | "ABANDONED";
}

const apiClient = new APIClient<QuizSessionSummary>("/quiz-sessions");

const useQuizSession = (uuid: string, enabled: boolean) =>
  useQuery({
    queryKey: ["quiz-session", uuid],
    queryFn: () => apiClient.get(uuid),
    enabled,
    staleTime: ms("24h"),
  });

export default useQuizSession;
