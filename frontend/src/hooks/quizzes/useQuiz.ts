import { useQuery } from "@tanstack/react-query";
import APIClient from "../../services/api-client";
import type QuizEdit from "../../entities/QuizEdit";

const apiClient = new APIClient<QuizEdit>("/quizzes");

const useQuiz = (quizId: number) =>
  useQuery({
    queryKey: ["quizzes", quizId],
    queryFn: () => apiClient.get(quizId),
  });

export default useQuiz;
