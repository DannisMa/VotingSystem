<script setup>
import { ref, onMounted } from 'vue';
import axios from 'axios';
const userName = ref('');
const items = ref([]);
const selectedItem = ref([]);
const API_URL = 'http://localhost:8080/api/voting';

const fetchItems = async () => 
{
    try 
    {
        const response = await fetch(`${API_URL}/items`);
        const data = await response.json();
        // data.forEach(element => {
        //     console.log('ID:', element.id, 'Name:', element.itemName, 'Vote:', element.voteCount);
        // });
        items.value = data;
    }   
    catch (error) 
    {
        alert('取得投票項目失敗');
        console.error(error);    
    }
}

const submitVote = async () => 
{
    if(!userName.value)
    {
        alert('請輸入使用者名稱');
        return;   
    }
    const invaildChars = /[\\\/:\*\?"<>\|]/;
    if(invaildChars.test(userName.value))
    {
        alert('使用者名稱包含不允許的字元：\\ / : * ? " < > |');
        return;   
    }
    if(selectedItem.value.length === 0)
    {
        alert('請選擇投票項目');
        return;   
    }

    try
    {
        const payload = {"userName": userName.value, "itemIds": selectedItem.value};
        await axios.post(`${API_URL}/vote`, payload);
        alert('投票成功');
    }catch(error)
    {
        alert('投票失敗');
        console.error(error);
    }
}

onMounted(() => 
{
    fetchItems();
});
</script>

<template>
    <div class="container">
        <h1>投票系統</h1>
        <div class="loging_box">
            <label>使用者名稱：</label>
            <input v-model="userName" type="text" placeholder="請輸入使用者名稱" />
        </div>
    </div>
    <div class="voting-list">
      <div v-for="item in items" :key="item.id" class="voting_items">
        <label class="checkbox-label">
          <input 
            type="checkbox" 
            :value="item.id" 
            v-model="selectedItem"
          > 
          <span class="item-name">{{ item.itemName }}</span>
        </label>
        <div class="vote-count">目前票數: {{ item.voteCount }}</div>
      </div>
    </div>
    <button @click="submitVote" class="submit-button">提交投票</button>
</template>