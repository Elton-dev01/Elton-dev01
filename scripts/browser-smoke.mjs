import { chromium } from 'playwright';
import { mkdir } from 'node:fs/promises';
import assert from 'node:assert/strict';

const browser=await chromium.launch({headless:true});
try {
 const page=await browser.newPage({viewport:{width:1365,height:900}});
 const errors=[];page.on('pageerror',e=>errors.push(e.message));
 const login=async (username,password)=>{
   await page.goto('http://localhost:8080/');
   await page.getByLabel('Usuário').fill(username);
   await page.getByLabel('Senha').fill(password);
   await page.getByRole('button',{name:'Entrar',exact:true}).click();
   await page.waitForFunction(user=>document.getElementById('account')?.textContent===user,username);
 };
 await login('operator',process.env.NETOPS_OPERATOR_PASSWORD);
 await page.getByLabel('Descrição').fill('Intermitência no enlace metropolitano');
 await page.getByLabel('Local / equipamento').fill('POP Recife — laboratório');
 await page.getByLabel('Severidade').selectOption('HIGH');
 await page.getByRole('button',{name:'Registrar',exact:true}).click();
 const row=page.getByRole('row').filter({hasText:'Intermitência no enlace metropolitano'});
 await row.waitFor();await row.getByRole('button',{name:'Detalhes'}).click();
 await page.getByLabel('Nota técnica').fill('Verificação de enlace iniciada');
 await page.getByRole('button',{name:'Salvar etapa'}).click();
 await page.locator('#events').getByText('Verificação de enlace iniciada',{exact:false}).waitFor();
 assert.match(await row.innerText(),/Investigando/);
 await mkdir('artifacts',{recursive:true});
 await page.screenshot({path:'artifacts/netops-dashboard.png',fullPage:true});
 await page.getByRole('button',{name:'Sair',exact:true}).click();
 await login('viewer',process.env.NETOPS_VIEWER_PASSWORD);
 await page.getByRole('row').filter({hasText:'Intermitência no enlace metropolitano'}).waitFor();
 assert.equal(await page.locator('#create-panel').isVisible(),false);
 assert.deepEqual(errors,[]);
 console.log('Browser smoke passed: login, creation, status transition, audit and viewer restrictions.');
}finally{await browser.close();}
