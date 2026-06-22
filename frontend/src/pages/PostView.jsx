import React, {useEffect, useState} from 'react'
import { useParams, Link } from 'react-router-dom'

export default function PostView(){
  const {id} = useParams()
  const [post,setPost] = useState(null)
  const [comment,setComment] = useState('')

  useEffect(()=>{
    fetch(`/api/posts/${id}`)
      .then(r=>{ if(!r.ok) throw new Error('Not found'); return r.json() })
      .then(setPost).catch(()=>setPost(null))
  },[id])

  function submitComment(e){
    e.preventDefault()
    if(!comment.trim()) return
    fetch(`/api/posts/${id}/comments`,{method:'POST',headers:{'Content-Type':'application/json'},body:JSON.stringify({content:comment})})
      .then(r=>r.json()).then(c=>{
        setComment('')
        setPost(p=> ({...p, comments:[...(p.comments||[]), c]}))
      }).catch(console.error)
  }

  if(post===null) return <div className="max-width-520 card">Post not found</div>

  return (
    <div className="max-width-900 fade-in">
      <div className="panel">
        <h2>{post.title}</h2>
        <div className="post-meta">by <strong>{post.author}</strong> · <span>{new Date(post.createdAt).toLocaleString()}</span></div>
        <div style={{marginTop:12}} dangerouslySetInnerHTML={{__html: post.content}}></div>
        <div style={{marginTop:12}} className="inline-row">
          <Link to={`/posts/${post.id}/edit`} className="btn small">Edit</Link>
          <Link to="/" className="btn ghost">Back</Link>
        </div>
      </div>

      <section className="stack" style={{marginTop:18}}>
        <h3>Comments</h3>
        {(post.comments||[]).map(c=> (
          <div key={c.id} className="comment">
            <div className="avatar" data-author={c.author}>{(c.author||'A').split(' ').map(s=>s[0]).slice(0,2).join('').toUpperCase()}</div>
            <div className="comment-body">
              <div>{c.content}</div>
              <div className="comment-meta">by <strong>{c.author}</strong> · <span>{new Date(c.createdAt).toLocaleString()}</span></div>
            </div>
          </div>
        ))}

        <form onSubmit={submitComment} className="panel">
          <label>Comment<textarea value={comment} onChange={e=>setComment(e.target.value)} required></textarea></label>
          <div><button className="btn" type="submit">Add comment</button></div>
        </form>
      </section>
    </div>
  )
}
