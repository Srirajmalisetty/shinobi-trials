/**
 * Directory: frontend/src/api/
 * Defines: submissionApi — submits exam answers for grading and fetches graded submission breakdowns.
 * Calls: api/client.ts -> backend SubmissionController (/api/submissions, /api/submissions/:id).
 * Called by: QuizAttemptPage.tsx, ResultsPage.tsx.
 */
import { apiClient } from './client';
import { SubmissionRequest, SubmissionResponse } from '../types/quiz';

export const submissionApi = {
  /**
   * Submit raw exam answers for server-side grading via Strategy Pattern & AI Sensei
   */
  submitQuiz: (request: SubmissionRequest): Promise<SubmissionResponse> => {
    return apiClient<SubmissionResponse>('/api/submissions', {
      method: 'POST',
      body: JSON.stringify(request),
    });
  },

  /**
   * Retrieve a previous submission result by ID
   */
  getSubmission: (id: number): Promise<SubmissionResponse> => {
    return apiClient<SubmissionResponse>(`/api/submissions/${id}`);
  },
};
