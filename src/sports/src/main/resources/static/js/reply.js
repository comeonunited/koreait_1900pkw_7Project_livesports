/**
 * 	reply.js
 */

console.log("Reply Service Module....");

var replyService = (function(){
    // 댓글 추가
    function add(reply, callback, error){
        console.log("add reply...................");
        $.ajax({
            type : 'post',
            url : '/replies/new', // 댓글 등록 컨트롤러 URL (예: /replies/new)
            data : JSON.stringify(reply),
            contentType : "application/json; charset=utf-8",
            success : function(result, status, xhr){
                if(callback){
                    callback(result);
                }
            },
            error : function(xhr, status, er){
                if(error){
                    error(er);
                }
            }
        });
    }

    // 댓글 목록 가져오기
    function getList(bno, callback, error){
        $.getJSON("/replies/pages/" + bno + ".json", function(data){ // 댓글 목록 조회 URL (예: /replies/pages/{bno}.json)
            if(callback){
                callback(data);
            }
        }).fail(function(xhr, status, err){
            if(error){
                error(err);
            }
        });
    }

    // 댓글 삭제
    function remove(rno, callback, error){
        $.ajax({
            type : 'delete',
            url : '/replies/' + rno, // 댓글 삭제 컨트롤러 URL (예: /replies/{rno})
            success : function(result, status, xhr){
                if(callback){
                    callback(result);
                }
            },
            error : function(xhr, status, er){
                if(error){
                    error(er);
                }
            }
        });
    }

    // 댓글 수정
    function modify(reply, callback, error){
        console.log("rno: " + reply.rno);
        $.ajax({
            type : 'put', // 또는 'patch'
            url : '/replies/' + reply.rno, // 댓글 수정 컨트롤러 URL (예: /replies/{rno})
            data : JSON.stringify(reply),
            contentType : "application/json; charset=utf-8",
            success : function(result, status, xhr){
                if(callback){
                    callback(result);
                }
            },
            error : function(xhr, status, er){
                if(error){
                    error(er);
                }
            }
        });
    }

    // 댓글 개별 조회 (선택적)
    function get(rno, callback, error){
        $.getJSON("/replies/" + rno + ".json", function(data){ // 댓글 단일 조회 URL (예: /replies/{rno}.json)
            if(callback){
                callback(data);
            }
        }).fail(function(xhr, status, err){
            if(error){
                error(err);
            }
        });
    }

    return {
        add : add,
        getList : getList,
        remove : remove,
        modify : modify,
        get : get
    };
})();