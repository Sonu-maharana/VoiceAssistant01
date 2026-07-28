const chatBox = document.getElementById("chatBox");

const sendBtn = document.getElementById("sendBtn");

const clearBtn = document.getElementById("clearBtn");

const input = document.getElementById("userInput");

function addUserMessage(message){


	chatBox.innerHTML += `
	<div class="user">
	    <strong>You:</strong><br>
	    ${message}
	</div>
	`;
	
    chatBox.scrollTop = chatBox.scrollHeight;

}

function addAssistantMessage(message){

	chatBox.innerHTML +=
	    "<div class='assistant-message'>" +
	    "<b>Assistant:</b><br>" +
	    marked.parse(message) +
	    "</div>";

    chatBox.scrollTop = chatBox.scrollHeight;

}

sendBtn.onclick = function(){

    const message = input.value.trim();

    if(message==="") return;

    addUserMessage(message);

    input.value="";

    // Backend connection will be added in Module 2

	fetch("AssistantServlet", {

	    method: "POST",

	    headers: {
	        "Content-Type": "application/x-www-form-urlencoded"
	    },

	    body: "command=" + encodeURIComponent(message)

	})
	.then(response => response.text())
	.then(data => {

	    addAssistantMessage(data);

	})
	.catch(error => {

	       console.error(error);

	       addAssistantMessage("Unable to contact the server.");

	});

}

clearBtn.onclick=function(){

    chatBox.innerHTML="";

    addAssistantMessage("Chat cleared.");

}

input.addEventListener("keypress",function(e){

    if(e.key==="Enter"){

        sendBtn.click();

    }

});

setInterval(() => {

document.getElementById("clock").innerHTML =
new Date().toLocaleTimeString();

},1000);