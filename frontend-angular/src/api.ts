const BASE_URL = (import.meta as any).env?.VITE_API_URL || 'http://localhost:8080/api'

export async function getProperties() {
  const res = await fetch(`${BASE_URL}/properties`)
  if (!res.ok) throw new Error('加载失败')
  return res.json()
}
