<script setup>
import { ref, onMounted } from 'vue';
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
        data.forEach(element => {
            console.log('ID:', element.id, 'Name:', element.itemName, 'Vote:', element.voteCount);
        });
        //items.value = await response.itemName();
    }   
    catch (error) 
    {
        alert('取得投票項目失敗');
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
</template>