const statuses = [
  "UPLOADED",
  "ON_EDIT",
  "CONFIRMED",
  "SUSPENDED",
  "REJECTED",
] as const;

export type Status = (typeof statuses)[number];

export const statusColorMap = {
  UPLOADED: "gray",
  ON_EDIT: "yellow",
  CONFIRMED: "green",
  SUSPENDED: "blue",
  REJECTED: "red",
} satisfies Record<Status, string>;

export default statuses;
