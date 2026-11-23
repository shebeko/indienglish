import type { OptionsMap } from "./OptionsMap";

export interface QuizSessionQuestion {
  position: number;
  pictureUrl: string | null;
  question: string;
  options: OptionsMap;
  multipleChoice: boolean;
  selectedOptions: string[];
}
