export interface WorkRecord {
  id: string;
  employeeName: string;
  checkInTime: string;
  checkOutTime?: string;
  durationMinutes?: number;
}
