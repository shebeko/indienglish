import type Category from "./Category";
import type { OptionsMap } from "./OptionsMap";
import type Source from "./Source";
import type { Status } from "./Status";
import type Topic from "./Topic";

export default interface QuizEdit {
  id: number;
  postId: number;
  options: OptionsMap;
  rightOptions: string[];
  question: string;
  source: Source | null;
  topics: Topic[];
  categories: Category[];
  comment: string | null;
  multipleChoice: boolean;
  postDate: string;
  difficultyLevel: "EASY" | "MEDIUM" | "ADVANCED" | "VERY_DIFFICULT";
  status: Status;
  pictureUrl: string;
}
