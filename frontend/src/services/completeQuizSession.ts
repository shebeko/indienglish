import quizSessionClient from "./quiz-session-client";

export interface CompleteQuizSessionRequest {
  position: number;
  selectedOptions: string[];
}

const completeQuizSession = (
  sessionUuid: string,
  data: CompleteQuizSessionRequest,
): Promise<void> =>
  quizSessionClient.post<CompleteQuizSessionRequest, void>(
    data,
    `/${sessionUuid}/complete`,
  );

export default completeQuizSession;
