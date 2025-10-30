import 'zone.js'
import { Component, effect, signal } from '@angular/core'
import { bootstrapApplication } from '@angular/platform-browser'
import { CommonModule } from '@angular/common'
import { getProperties } from './api'
import type { Property } from './types'

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule],
  template: `
    <div style="margin:24px; font-family: system-ui, -apple-system, Segoe UI, Roboto, Ubuntu, Cantarell, Noto Sans, Helvetica Neue, Arial">
      <h1>物业管理系统（Angular）</h1>
      <div *ngIf="loading()">加载中...</div>
      <div *ngIf="error()" style="color:red">{{ error() }}</div>
      <div style="display:grid; gap:8px">
        <div *ngFor="let p of items()" style="display:flex; gap:8px; align-items:center">
          <div style="flex:1">
            <div style="font-weight:600">{{ p.name }}</div>
            <div style="color:#666">{{ p.address }}</div>
          </div>
        </div>
      </div>
    </div>
  `
})
class AppComponent {
  items = signal<Property[]>([])
  loading = signal(true)
  error = signal<string | null>(null)

  constructor() {
    this.load()
  }

  async load() {
    this.loading.set(true)
    this.error.set(null)
    try {
      const data: Property[] = await getProperties()
      this.items.set(data)
    } catch (e: any) {
      this.error.set(e?.message || '加载失败')
    } finally {
      this.loading.set(false)
    }
  }
}

bootstrapApplication(AppComponent)
