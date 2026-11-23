import type { CreateQuizSessionRequest } from "../dto/session/CreateQuizSessionRequest";
import type { CreateQuizSessionResponse } from "../dto/session/CreateQuizSessionResponse";
import quizSessionClient from "./quiz-session-client";

const createQuizSession = (
  request: CreateQuizSessionRequest,
): Promise<CreateQuizSessionResponse> => {
  return quizSessionClient.post<
    CreateQuizSessionRequest,
    CreateQuizSessionResponse
  >(request);
};

export default createQuizSession;
