const BASE_URL = import.meta.env.VITE_API_URL || 'http://localhost:8080/api'

export async function getProperties() {
  const res = await fetch(`${BASE_URL}/properties`)
  if (!res.ok) throw new Error('Failed to fetch properties')
  return res.json()
}

export async function createProperty(data: { name: string; address: string }) {
  const res = await fetch(`${BASE_URL}/properties`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(data)
  })
  if (!res.ok) throw new Error('Failed to create property')
  return res.json()
}

export async function updateProperty(id: number, data: { name: string; address: string }) {
  const res = await fetch(`${BASE_URL}/properties/${id}`, {
    method: 'PUT',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(data)
  })
  if (!res.ok) throw new Error('Failed to update property')
  return res.json()
}

export async function deleteProperty(id: number) {
  const res = await fetch(`${BASE_URL}/properties/${id}`, { method: 'DELETE' })
  if (!res.ok && res.status !== 204) throw new Error('Failed to delete property')
}
