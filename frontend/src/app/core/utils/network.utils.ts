export async function fetchWithTimeout(
    url: string,
    options: RequestInit,
    timeoutMs = 5000
): Promise<Response> {
    const controller = new AbortController();
    const timeout = setTimeout(() => controller.abort(), timeoutMs);
    try {
        const response = await fetch(url, { ...options, signal: controller.signal });
        clearTimeout(timeout);
        return response;
    } catch (error) {
        clearTimeout(timeout);
        if ((error as any).name === 'AbortError') {
        throw new Error('La richiesta al server è scaduta.');
        }
        throw error;
    }
}