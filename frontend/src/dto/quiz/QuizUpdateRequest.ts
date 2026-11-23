import type { Status } from "../../entities/Status";

export interface QuizUpdateRequest {
  categoryIds: number[];
  topicIds: number[];
  sourceId: number | null;
  status: Status;
  comment: string | null;
}
