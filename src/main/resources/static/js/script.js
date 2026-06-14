function replaceAll(expression, org, dest){  
    return expression.split(org).join(dest);  
}

function convertMongolToSpelling( text ) {
	var sb = "";
	for ( var i = 0; i < text.length; i++) {
		var ch = text.charAt(i)
		if ( 		ch == "\u180A" ) {	sb += "\u2010";
		} else if ( ch == "\u180B" ) {	sb += "'";
		} else if ( ch == "\u180C" ) {	sb += "\"";
		} else if ( ch == "\u180D" ) {	sb += "`";
		} else if ( ch == "\u180E" ) {	sb += "_"; //
		} else if ( ch == "\u1820" ) {	sb += "ɑ"; //ᠠ
		} else if ( ch == "\u1821" ) {	sb += "e"; //ᠡ
		} else if ( ch == "\u1822" ) {	sb += "i"; //ᠢ
		} else if ( ch == "\u1823" ) {	sb += "o"; //ᠣ
		} else if ( ch == "\u1824" ) {	sb += "u"; //ᠤ
		} else if ( ch == "\u1825" ) {	sb += "ö"; //ᠥ
		} else if ( ch == "\u1826" ) {	sb += "ü"; //ᠦ
		} else if ( ch == "\u1827" ) {	sb += "ë"; //ᠧ
		} else if ( ch == "\u1828" ) {	sb += "n"; //ᠨ
		} else if ( ch == "\u1829" ) {	sb += "ŋ"; //ᠩ
		} else if ( ch == "\u182A" ) {	sb += "b"; //ᠪ
		} else if ( ch == "\u182B" ) {	sb += "p"; //ᠫ
		} else if ( ch == "\u182C" ) {	sb += "x"; //ᠬ
		} else if ( ch == "\u182D" ) {	sb += "ɡ"; //ᠭ
		} else if ( ch == "\u182E" ) {	sb += "m"; //ᠮ
		} else if ( ch == "\u182F" ) {	sb += "l"; //ᠯ
		} else if ( ch == "\u1830" ) {	sb += "s"; //ᠰ
		} else if ( ch == "\u1831" ) {	sb += "š"; //ᠱ
		} else if ( ch == "\u1832" ) {	sb += "t"; //ᠲ
		} else if ( ch == "\u1833" ) {	sb += "d"; //ᠳ
		} else if ( ch == "\u1834" ) {	sb += "č"; //ᠴ
		} else if ( ch == "\u1835" ) {	sb += "ǰ"; //ᠵ
		} else if ( ch == "\u1836" ) {	sb += "y"; //ᠶ
		} else if ( ch == "\u1837" ) {	sb += "r"; //ᠷ
		} else if ( ch == "\u1838" ) {	sb += "w"; //ᠸ
		} else if ( ch == "\u1839" ) {	sb += "f"; //ᠹ
		} else if ( ch == "\u183A" ) {	sb += "k"; //ᠺ
		} else if ( ch == "\u183B" ) {	sb += "ḳ"; //ᠻ
		} else if ( ch == "\u183C" ) {	sb += "c"; //ᠼ
		} else if ( ch == "\u183D" ) {	sb += "z"; //ᠽ
		} else if ( ch == "\u183E" ) {	sb += "h"; //ᠾ
		} else if ( ch == "\u183F" ) {	sb += "ž"; //ᠿ
		} else if ( ch == "\u1840" ) {	sb += "lh"; //ᡀ
		} else if ( ch == "\u1841" ) {	sb += "ẑ"; //ᡁ
		} else if ( ch == "\u1842" ) {	sb += "ĉ"; //ᡂ
		} else if ( ch == "\u202F" ) {	sb += "-"; //
		} else {						sb += ch;
		}
	}

	return sb;

}

function cyrillicToMongol() {
	document.getElementById("mongolDiv").innerHTML = "";
    var data = {text : $('#cyrillic').val(), sourceLanguage : $('input[name=sourceLanguage]:checked', '#myForm').val()};
    $.ajax({
        type: "POST",
        url: "convert",
        data: data,
        success: function(data, dataType) {
			document.getElementById("mongolDiv").innerHTML = data.replace(/\n/g, "<br />");
        },
        error: function(XMLHttpRequest, textStatus, errorThrown) {
                this;
                alert('Error : ' + errorThrown);
        }
    });
}

function htmlToText(html) {
	var tempDiv = document.createElement("DIV");
	tempDiv.innerHTML = html;
	return tempDiv.innerText;
}

function html2Text( html )
{
    var tagRegexp;
    
    // the following tags will be removed, but their contents will be maintained
    var tags_unwrap = [ 'a', 'b', 'span', 'i', 'em', 'u', 'strong', 'sup', 'center', 'font' ];
    
    // the following tags will be stripped, as well as their contents
    var tags_strip  = [ 'iframe', 'img', 'script', 'style', 'link', 'object', 'embed', 'table' ];
    
    // the following tags will include white space below
    var tags_block_level = [ 'p', 'blockquote', 'h1', 'h2', 'h3', 'h4', 'h5', 'h6' ];
    
    for( var i in tags_block_level )
    {
        tagRegexp = new RegExp( '\s+(\<'+tags_block_level[i]+'\>)' );
        html = html.replace( tagRegexp, '$1' );
    }
  
    // strip excess white space
    html = html.replace( /(\r\n|\r|\n)\s+/g, '\n' );
    
    tagRegexp = new RegExp( '\s*(<\/('+tags_block_level.concat(['div']).join('|')+')\s*>)\s+', 'gi' );
    html = html.replace( tagRegexp, '$1' );
    
    tagRegexp = new RegExp( '\s*(<('+tags_block_level.concat(['div']).join('|')+')(\s+[^>]+){0,1}>)\s+', 'gi' );
    html = html.replace( tagRegexp, '$1' );
    
    html = html.replace( /(\r\n|\r|\n)/g, '' );
    html = html.replace( /\s+/g, ' ' );
    
    // wrap in a div to allow modification
    $element = $( '<div>'+html+'</div>' );
    
    // we can add things to our html that we may want to exclude from the text
    // like call to action links
    $( '.hide-text', $element ).remove();
    
    // strip all the following tags, but keep the contents
    $( tags_unwrap.join(', '), $element ).each( function(){
        $( this ).replaceWith( $( this ).html() );
    });    
    
    // strip all the following tags, but keep the contents and add line breaks
    $( 'div', $element ).each( function(){
        $( this ).replaceWith( $( this ).html()+'\n' );
    });    
    
    $( tags_block_level.join(', '), $element ).each( function(){
        $( this ).replaceWith( $( this ).html()+'\n\n' );
    });
    
    // strip the following tags and any contents
    $( tags_strip.join(', ' ), $element ).remove();
    
    // replace ul and ol tags
    replaceUls( $element );
    
    $( 'br', $element ).each( function(){
        $( this ).replaceWith( '\n' );
    });    
    
    // fetch the html
    var html = $element.html();
    
    // strip some excess white space
    //html = html.replace( /\n +/g, '\n' );
    html = html.replace( /^ +/g, '' );
    html = html.replace( / +$/g, '' );
    
    // return the html
    return html;
}

function replaceUls( $element, indent, number )
{    
    // our tab character
    var tab = '   ';
    
    if( ! indent ) indent = 1;
    if( ! number ) number = 0;
    
    var endcap = indent > 1 ? '' : '\n\n';
    var prefix = indent > 1 ? '\n\n' : '';
    
    var indentStr = new Array( indent+1 ).join( tab );
    
    // iterate over OL tags
    $( '> OL', $element ).each( function( index, ol ){
    
        $( '> li', $( ol ) ).each( function( index, li ){
    
            // we use numbered strings like '3.2.1' to show numbering nesting
            var olnumber = index+1;
            if( number ) olnumber = number + '.' + olnumber
            
            // replace any child tags
            replaceUls( $( this ), indent + 1, olnumber );
            
            // create the bullet
            var bullet = prefix+indentStr+olnumber+'. '+$( li ).text() + endcap;
            $( li ).replaceWith( bullet );
        });
        
        $( ol ).replaceWith( $( ol ).html() );
    });
    
    // iterate over UL tags
    $( '> UL', $element ).each( function( index, ul ){
    
        $( '> li', $( ul ) ).each( function( index, li ){
    
            // replace any child tags
            replaceUls( $( this ), indent + 1 );
            
            var bullet = prefix+indentStr+'-  '+$( li ).text() + endcap;
            $( li ).replaceWith( bullet );
        });
        
        $( ul ).replaceWith( $( ul ).html() );
    });
}
