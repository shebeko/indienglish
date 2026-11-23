import type { Status } from "../../entities/Status";

export default interface QuizCardDto {
  id: string;
  status: Status;
  pictureUrl: string;
}
