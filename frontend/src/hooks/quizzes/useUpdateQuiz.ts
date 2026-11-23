import { useMutation, useQueryClient } from "@tanstack/react-query";
import type QuizEdit from "../../entities/QuizEdit";
import { toaster } from "../../components/ui/toaster";
import type { QuizUpdateRequest } from "../../dto/quiz/QuizUpdateRequest";
import apiClient from "../../services/quiz-client";

const useUpdateQuiz = (id: number) => {
  const queryClient = useQueryClient();
  return useMutation({
    mutationFn: (request: QuizUpdateRequest) =>
      apiClient.patch<QuizUpdateRequest, QuizEdit>(`/${id}`, request),
    onSuccess: (data: QuizEdit) => {
      queryClient.setQueryData<QuizEdit>(["quizzes", id], data);
      queryClient.invalidateQueries({
        queryKey: ["browse_quizzes"],
      });
      toaster.create({
        title: "Quiz updated successfully",
        type: "success",
      });
    },
    onError: (error: Error) => {
      toaster.create({
        title: "Failed to update quiz",
        description: error.message,
        type: "error",
      });
    },
  });
};

export default useUpdateQuiz;
