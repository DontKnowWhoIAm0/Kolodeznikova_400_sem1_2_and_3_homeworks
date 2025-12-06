<html lang="en">
<#include "WEB-INF/templates/base.ftl">
<#macro title>Sign Up</#macro>

<#macro content>

    <#if error??>
        <#if error == "1">
            <p>Blank login or password</p>
        <#elseif error == "2">
            <p>Such login already exists</p>
        </#if>
    </#if>

    <form method="post" action="signup">
        Login: <input type="text" name="login" placeholder="create login"><br>
        Password: <input type="password" name="password" placeholder="create password"><br>
        <input type="submit" value="Sign Up">
    </form>

</#macro>
</html>