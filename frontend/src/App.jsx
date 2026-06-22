import React, { useState, useEffect } from 'react'
import { Routes, Route, Link } from 'react-router-dom'
import PostList from './components/PostList'
import PostView from './pages/PostView'
import PostForm from './pages/PostForm'

export default function App(){
  const [theme, setTheme] = useState(localStorage.getItem('theme') || 'dark')

  useEffect(() => {
    if (theme === 'light') document.body.classList.add('light')
    else document.body.classList.remove('light')
    localStorage.setItem('theme', theme)
  }, [theme])

  return (
    <>
      <header className="header">
        <div className="logo"><div className="mark">SB</div><div>
          <h2 style={{margin:0}}>SimpleBlog</h2>
          <div className="muted">Unified UI — same app look and feel</div>
        </div></div>
        <div style={{display:'flex',gap:10}}>
          <Link to="/posts/new" className="btn small">New Post</Link>
          <button className="theme-toggle" onClick={() => setTheme(t => t === 'dark' ? 'light' : 'dark')}>🌓</button>
        </div>
      </header>

      <main>
        <Routes>
          <Route path="/" element={<PostList/>} />
          <Route path="/posts/new" element={<PostForm/>} />
          <Route path="/posts/:id/edit" element={<PostForm/>} />
          <Route path="/posts/:id" element={<PostView/>} />
        </Routes>
      </main>
    </>
  )
}
