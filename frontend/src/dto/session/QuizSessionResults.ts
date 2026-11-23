import type Source from "../../entities/Source";
import type { QuizSessionQuestion } from "../../entities/QuizSessionQuestion";
import type Topic from "../../entities/Topic";
import type Category from "../../entities/Category";

type DifficultyLevelName = "EASY" | "MEDIUM" | "ADVANCED" | "VERY_DIFFICULT";

export interface QuizSessionSettings {
  categories: Category[];
  source: Source | null;
  level: DifficultyLevelName | null;
}

interface QuizSessionResultQuestion extends QuizSessionQuestion {
  source: Source;
  topics: Topic[];
  categories: Record<number, Category[]>;
  correctOptions: string[];
  isCorrect: boolean | null;
  comment: string | null;
}

export interface QuizSessionResults {
  settings: QuizSessionSettings;
  questions: QuizSessionResultQuestion[];
}
