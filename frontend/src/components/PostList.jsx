import React, {useEffect, useState} from 'react'
import { Link } from 'react-router-dom'

export default function PostList(){
  const [posts, setPosts] = useState([])

  useEffect(()=>{
    fetch('/api/posts')
      .then(r=>r.json()).then(setPosts).catch(console.error)
  },[])

  return (
    <div>
      <h2 style={{marginTop:0}}>Posts</h2>
      <div className="posts">
        {posts.map((p, index)=> (
          <div className="card postCard fade-in" key={p.id} style={{ animationDelay: `${index * 0.05}s` }}>
            <h3><Link to={`/posts/${p.id}`} style={{color:'inherit',textDecoration:'none'}}>{p.title}</Link></h3>
            <div className="post-meta">by <strong>{p.author}</strong></div>
            <p className="post-excerpt">{(p.content||'').slice(0,160)}{p.content && p.content.length>160? '...':''}</p>
            <div className="center"><Link className="btn small" to={`/posts/${p.id}`}>Read</Link></div>
          </div>
        ))}
      </div>
    </div>
  )
}
