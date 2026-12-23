"use strict";
const $=id=>document.getElementById(id);
const statuses={OPEN:"Em aberto",INVESTIGATING:"Investigando",RESOLVED:"Resolvido"};
const severities={LOW:"Baixa",MEDIUM:"Média",HIGH:"Alta",CRITICAL:"Crítica"};
let session,page=0,selected=null;
function message(text,error=false){$("message").textContent=text;$("message").classList.toggle("error",error);}
async function api(path,method="GET",body){
 const headers={Accept:"application/json"};
 if(body){headers["Content-Type"]="application/json";headers[session.csrfHeader]=session.csrfToken;}
 const response=await fetch("/api"+path,{method,headers,body:body?JSON.stringify(body):undefined});
 if(response.redirected){location.href="/login.html";throw Error("Sessão encerrada");}
 if(!response.ok){
  const reasons={400:"Revise os campos",403:"Ação não autorizada",404:"Incidente inexistente",409:"Conflito: recarregue o incidente antes de tentar novamente"};
  throw Error(reasons[response.status]||"Não foi possível concluir a operação");
 }
 return response.json();
}
function td(row,text){const c=row.insertCell();c.textContent=text;return c;}
async function refresh(){
 const data=await api("/incidents?page="+page);
 $("rows").replaceChildren();$("empty").hidden=data.length!==0;
 for(const item of data){
  const row=$("rows").insertRow();td(row,"#"+item.id+" · "+item.title);td(row,item.site);
  const severity=td(row,"");const tag=document.createElement("span");tag.className="tag "+item.severity;tag.textContent=severities[item.severity];severity.append(tag);
  td(row,statuses[item.status]);const action=td(row,"");const button=document.createElement("button");button.textContent="Detalhes";button.addEventListener("click",()=>detail(item.id).catch(e=>message(e.message,true)));action.append(button);
 }
 for(const status of Object.keys(statuses))$(status.toLowerCase()).textContent=data.filter(i=>i.status===status).length;
 $("page").textContent=String(page+1);$("prev").disabled=page===0;$("next").disabled=data.length<50;
}
async function detail(id){
 selected=await api("/incidents/"+id);const events=await api("/incidents/"+id+"/timeline");
 $("detail-title").textContent="#"+id+" · "+selected.title;
 $("events").replaceChildren();for(const e of events){const li=document.createElement("li");li.textContent=new Date(e.occurredAt).toLocaleString("pt-BR")+" — "+e.actor+": "+(e.fromStatus?statuses[e.fromStatus]+" → ":"")+statuses[e.toStatus]+" · "+e.note;$("events").append(li);}
 const next={OPEN:"INVESTIGATING",INVESTIGATING:"RESOLVED",RESOLVED:"OPEN"}[selected.status];
 const select=$("transition").elements.status;select.replaceChildren(new Option(statuses[next],next));$("transition").hidden=!session.operator;$("detail").hidden=false;
}
function bind(id,fn){$(id).addEventListener("click",()=>fn().catch(e=>message(e.message,true)));}
function submit(id,fn){$(id).addEventListener("submit",async e=>{e.preventDefault();const button=e.currentTarget.querySelector("button");button.disabled=true;try{await fn(e.currentTarget);message("Operação concluída.");}catch(err){message(err.message,true);}finally{button.disabled=false;}});}
(async()=>{
 try{
  session=await api("/session");$("account").textContent=session.username;$("logout-token").value=session.csrfToken;$("create-panel").hidden=!session.operator;
  bind("refresh",refresh);bind("prev",async()=>{if(page>0){page--;await refresh();}});bind("next",async()=>{page++;await refresh();});bind("close-detail",async()=>{$("detail").hidden=true;selected=null;});
  submit("create",async form=>{const values=Object.fromEntries(new FormData(form));await api("/incidents","POST",values);form.reset();page=0;await refresh();});
  submit("transition",async form=>{const values=Object.fromEntries(new FormData(form));const id=selected.id;await api("/incidents/"+id+"/status","PATCH",{...values,version:selected.version});form.reset();await refresh();await detail(id);});
  await refresh();
 }catch(e){message(e.message,true);}
})();