export interface ApiProblem {
  type?: string;
  title?: string;
  status?: number;
  detail?: string;
  instance?: string;
  code?: string;
}

export class ApiError extends Error {
  readonly status: number;
  readonly problem?: ApiProblem;

  constructor(message: string, status: number, problem?: ApiProblem) {
    super(message);
    this.name = "ApiError";
    this.status = status;
    this.problem = problem;
  }
}

export const createApiError = (
  problem: ApiProblem,
  httpStatus: number,
): ApiError => {
  return new ApiError(
    problem.detail ?? problem.title ?? "An unexpected error occurred",
    httpStatus,
    problem,
  );
};
