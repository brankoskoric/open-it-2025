// @ts-ignore
import React from 'react';

function XSSVulnerableComponent() {
    // @ts-ignore
    const [userInput, setUserInput] = useState('<img src=x onerror=alert("XSS_Attack_Executed")>');

    return (
        <div>
            {/*
                dangerouslySetInnerHTML is a React attribute
                used to programmatically set the innerHTML of a DOM element
            */}

            {/* XSS Attack */}
            <div
                dangerouslySetInnerHTML={{__html: userInput}}
            />
        </div>
    );
}

function XSSSafeComponent() {
    // @ts-ignore
    const [userInput, setUserInput] = useState('<img src=x onerror=alert("XSS_Attack_Executed")>');

    return (
        <div>
            {/* Safe */}
            <div style={{border: '1px solid green', padding: '10px'}}>
                {userInput}
            </div>

            <p>Shown as a text: {'<img src=x onerror=alert("XSS_Attack_Executed")>'}</p>
        </div>
    );
}

export default XSSVulnerableComponent;