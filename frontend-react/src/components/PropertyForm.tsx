import { useEffect, useState } from 'react'
import type { Property } from '../types'

interface Props {
  initial?: Property | null
  onSubmit: (data: { name: string; address: string }) => Promise<void>
  onCancel?: () => void
}

export function PropertyForm({ initial, onSubmit, onCancel }: Props) {
  const [name, setName] = useState('')
  const [address, setAddress] = useState('')
  const [loading, setLoading] = useState(false)
  const [error, setError] = useState<string | null>(null)

  useEffect(() => {
    if (initial) {
      setName(initial.name)
      setAddress(initial.address)
    }
  }, [initial])

  async function handleSubmit(e: React.FormEvent) {
    e.preventDefault()
    setLoading(true)
    setError(null)
    try {
      await onSubmit({ name, address })
      setName('')
      setAddress('')
    } catch (e: any) {
      setError(e?.message || '提交失败')
    } finally {
      setLoading(false)
    }
  }

  return (
    <form onSubmit={handleSubmit} style={{ display: 'grid', gap: 8, maxWidth: 400 }}>
      <input
        placeholder="项目名称"
        value={name}
        onChange={e => setName(e.target.value)}
        required
      />
      <input
        placeholder="地址"
        value={address}
        onChange={e => setAddress(e.target.value)}
        required
      />
      {error && <div style={{ color: 'red' }}>{error}</div>}
      <div style={{ display: 'flex', gap: 8 }}>
        <button disabled={loading} type="submit">{initial ? '保存' : '新增'}</button>
        {onCancel && (
          <button disabled={loading} type="button" onClick={onCancel}>取消</button>
        )}
      </div>
    </form>
  )
}
