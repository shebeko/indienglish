import { useQuery } from "@tanstack/react-query";
import APIClient from "../../services/api-client";
import ms from "ms";
import useEditorQueryStore from "../../store/editorStore";
import type QuizCardDto from "../../dto/quiz/QuizCardDto";

const apiClient = new APIClient<QuizCardDto>("/quizzes");

const useQuizzes = () => {
  const editorQuery = useEditorQueryStore((s) => s.editorQuery);
  return useQuery<QuizCardDto[], Error>({
    queryKey: ["browse_quizzes", editorQuery],
    queryFn: () =>
      apiClient.getAll({
        params: {
          status: editorQuery.status,
          searchText: editorQuery.searchText,
        },
      }),
    staleTime: ms("24h"),
  });
};

export default useQuizzes;
