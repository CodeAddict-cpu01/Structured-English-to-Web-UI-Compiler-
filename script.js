function sendInput() {

    let input =
        document.getElementById("inputBox").value;

    document.getElementById("history").innerHTML +=
        `<div class="command">> ${input}</div>`;

    fetch("process.php", {

        method: "POST",

        headers: {
            "Content-Type":
            "application/x-www-form-urlencoded"
        },

        body:
        "input=" + encodeURIComponent(input)

    })

    .then(res => res.text())

    .then(data => {

        if(data.includes("<script>")) {

            let js =
                data.replace("<script>","")
                    .replace("</script>","");

            eval(js);
        }

        else {

            document.getElementById("output")
                .innerHTML += data;
        }
    });

    document.getElementById("inputBox").value = "";
}