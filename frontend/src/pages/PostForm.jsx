import React, {useEffect, useState} from 'react'
import { useNavigate, useParams } from 'react-router-dom'

export default function PostForm(){
  const {id} = useParams()
  const navigate = useNavigate()
  const [title,setTitle] = useState('')
  const [content,setContent] = useState('')
  const [loading,setLoading] = useState(false)

  useEffect(()=>{
    if(id){
      fetch(`/api/posts/${id}`).then(r=>r.json()).then(p=>{
        setTitle(p.title||'')
        setContent(p.content||'')
      }).catch(console.error)
    }
  },[id])

  function submit(e){
    e.preventDefault(); setLoading(true)
    const payload = { id: id? Number(id): undefined, title, content }
    const url = id ? `/api/posts/${id}` : '/api/posts';
    const method = id ? 'PUT' : 'POST';
    fetch(url,{method,headers:{'Content-Type':'application/json'},body:JSON.stringify(payload)})
      .then(r=>r.json()).then(p=>{
        navigate(`/posts/${p.id}`)
      }).catch(err=>{console.error(err); setLoading(false)})
  }

  return (
    <div className="max-width-900 fade-in">
      <div className="panel editor">
        <h2>{id? 'Edit Post' : 'New Post'}</h2>
        <form onSubmit={submit}>
          <label>Title<input className="title" type="text" name="title" value={title} onChange={e=>setTitle(e.target.value)} required/></label>
          <label>Content<textarea name="content" required value={content} onChange={e=>setContent(e.target.value)}></textarea></label>
          <div className="inline-row"><button className="btn" type="submit" disabled={loading}>{loading? 'Saving...':'Save'}</button>
            <button className="btn ghost" type="button" onClick={()=>navigate(-1)}>Cancel</button></div>
        </form>
      </div>
    </div>
  )
}
