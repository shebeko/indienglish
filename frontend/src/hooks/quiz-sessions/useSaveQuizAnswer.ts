import { useMutation, useQueryClient } from "@tanstack/react-query";
import type { QuizSessionQuestion } from "../../entities/QuizSessionQuestion";
import quizSessionClient from "../../services/quiz-session-client";

interface SaveQuizAnswerRequest {
  selectedOptions: string[];
}

const useSaveQuizAnswer = (
  sessionUuid: string,
  position: number,
  selectedOptions: string[],
) => {
  const queryClient = useQueryClient();
  return useMutation({
    mutationFn: () =>
      quizSessionClient.patch<SaveQuizAnswerRequest, void>(
        `/${sessionUuid}/quizzes/${position}/answer`,
        { selectedOptions },
      ),

    onSuccess: () => {
      queryClient.setQueryData<QuizSessionQuestion>(
        ["quiz-session-question", sessionUuid, position],
        (oldData) => (oldData ? { ...oldData, selectedOptions } : oldData),
      );
    },
  });
};

export default useSaveQuizAnswer;
