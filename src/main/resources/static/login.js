"use strict";
const message=document.getElementById("login-message");
const params=new URLSearchParams(location.search);
if(params.has("error"))message.textContent="Usuário ou senha inválidos.";
else if(params.has("logout"))message.textContent="Sessão encerrada.";
fetch("/api/csrf",{headers:{Accept:"application/json"}}).then(r=>{if(!r.ok)throw Error();return r.json();}).then(data=>{
 const input=document.getElementById("token");input.name=data.parameter;input.value=data.token;
 document.getElementById("sign-in").disabled=false;
}).catch(()=>{message.textContent="Não foi possível iniciar sessão. Atualize a página.";});
