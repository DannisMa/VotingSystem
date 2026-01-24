<script setup>
import { ref, onMounted } from 'vue';
import axios from 'axios';

const account = ref('admin'); //TODO: remove hardcode
const password = ref('123');

const items = ref([]);
const newItemName = ref('');
const API_URL = 'http://localhost:8080/api/voting';

const fetchItems = async () => 
{
    try 
    {
        const response = await fetch(`${API_URL}/items`);
        const data = await response.json();
        items.value = data;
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
            </tr>
        </thead>
        <tbody>
            <tr v-for='item in items' :key='item.id' class="voting_items">
            <td>{{ item.id }}</td>
            <td>{{ item.itemName }}</td>
            <td>{{ item.voteCount }}</td>
            </tr>
        </tbody>
    </table>
  </div>
</template>