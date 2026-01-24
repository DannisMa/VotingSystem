<script setup>
import { ref, onMounted } from 'vue';
import axios from 'axios';

const account = ref('admin'); //TODO: remove hardcode
const password = ref('123');

const items = ref([]);
const newItemName = ref('');
const selectItemName = ref('');
const API_URL = 'http://localhost:8080/api/voting';

const fetchItems = async () => 
{
    try 
    {
        const response = await fetch(`${API_URL}/items`);
        const data = await response.json();
        items.value = data.map(item => ({
            ...item,
            editingName: item.itemName 
        }));
    }   
    catch (error) 
    {
        alert('取得投票項目失敗');
        console.error(error);    
    }
}

const addItem = async () => 
{
    try 
    {
        const invaildChars = /[\\\/:\*\?"<>\|]/;
        if(invaildChars.test(newItemName.value))
        {
            alert('物品名稱包含不允許的字元：\\ / : * ? " < > |');
            return;   
        }
        await axios.post(`${API_URL}/item?itemName=${newItemName.value}`, {}, {
            auth: {
                username: account.value,
                password: password.value
            }
        });
        fetchItems();
    }   
    catch (error) 
    {
        alert('新增投票項目失敗');
        console.error(error);    
    }
}

const updateItemName =async (itemId, newName) => 
{
    try 
    {
        const invaildChars = /[\\\/:\*\?"<>\|]/;
        if(invaildChars.test(newName))
        {
            alert('物品名稱包含不允許的字元：\\ / : * ? " < > |');
            return;   
        }
        const payload = {"itemId": itemId, "newName": newName};
        await axios.put(`${API_URL}/item`, payload, {
            auth: {
                username: account.value,
                password: password.value
            }
        });
        fetchItems();
    }   
    catch (error) 
    {
        alert('更新項目名稱失敗');
        console.error(error);    
    }
}
const deleteItem = async (itemId) => 
{
    try 
    {
        await axios.delete(`${API_URL}/item?itemId=${itemId}`, {
            auth: {
                username: account.value,
                password: password.value
            }
        });
        fetchItems();
    }   
    catch (error) 
    {
        alert('刪除投票項目失敗');
        console.error(error);    
    }
}

onMounted(() => 
{
    fetchItems();
});
</script>

<template>
  <div class='container'>
    <h1>管理者介面</h1>
    <div class='add_box'>
      <label for='newItemName'>新增投票項目名稱：</label>
      <input v-model='newItemName' type='text' id='newItemName' class='form-control' />
      <button @click='addItem'>新增項目</button>
    </div>
    <table>
        <thead>
            <tr>
            <th>項目ID</th>
            <th>項目名稱</th>
            <th>投票數</th>
            <th>新名稱</th>
            <th>更新按鈕</th>
            <th>刪除</th>
            </tr>
        </thead>
        <tbody>
            <tr v-for='item in items' :key='item.id'>
            <td>{{ item.id }}</td>
            <td>{{ item.itemName }}</td>
            <td>{{ item.voteCount }}</td>
            <td><input v-model="item.editingName" type="text" placeholder="輸入新名稱" /></td>
            <td><button @click="updateItemName(item.id, item.editingName)">更新</button></td>
            <td><button @click="deleteItem(item.id)">刪除</button></td>
            </tr>
        </tbody>
    </table>
  </div>
</template>