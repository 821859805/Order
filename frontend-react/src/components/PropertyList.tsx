import { useEffect, useState } from 'react'
import type { Property } from '../types'
import { createProperty, deleteProperty, getProperties, updateProperty } from '../api'
import { PropertyForm } from './PropertyForm'

export function PropertyList() {
  const [items, setItems] = useState<Property[]>([])
  const [loading, setLoading] = useState(true)
  const [editing, setEditing] = useState<Property | null>(null)
  const [error, setError] = useState<string | null>(null)

  async function load() {
    setLoading(true)
    setError(null)
    try {
      const data: Property[] = await getProperties()
      setItems(data)
    } catch (e: any) {
      setError(e?.message || '加载失败')
    } finally {
      setLoading(false)
    }
  }

  useEffect(() => { load() }, [])

  async function handleCreate(data: { name: string; address: string }) {
    await createProperty(data)
    await load()
  }

  async function handleUpdate(data: { name: string; address: string }) {
    if (!editing?.id) return
    await updateProperty(editing.id, data)
    setEditing(null)
    await load()
  }

  async function handleDelete(id: number) {
    if (!confirm('确认删除该物业?')) return
    await deleteProperty(id)
    await load()
  }

  return (
    <div style={{ display: 'grid', gap: 16 }}>
      <h2>物业列表</h2>
      {loading && <div>加载中...</div>}
      {error && <div style={{ color: 'red' }}>{error}</div>}

      <div style={{ display: 'grid', gap: 8 }}>
        {items.map(p => (
          <div key={p.id} style={{ display: 'flex', gap: 8, alignItems: 'center' }}>
            <div style={{ flex: 1 }}>
              <div style={{ fontWeight: 600 }}>{p.name}</div>
              <div style={{ color: '#666' }}>{p.address}</div>
            </div>
            <button onClick={() => setEditing(p)}>编辑</button>
            <button onClick={() => p.id && handleDelete(p.id)}>删除</button>
          </div>
        ))}
      </div>

      <h3>{editing ? '编辑物业' : '新增物业'}</h3>
      <PropertyForm
        initial={editing}
        onSubmit={editing ? handleUpdate : handleCreate}
        onCancel={() => setEditing(null)}
      />
    </div>
  )
}
