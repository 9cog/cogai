.class public final synthetic Lgrb;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/google/android/apps/miphone/aiai/textclassifier/service/QAiaiTextClassifierService;

.field public final synthetic b:Landroid/view/textclassifier/TextClassificationSessionId;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/apps/miphone/aiai/textclassifier/service/QAiaiTextClassifierService;Landroid/view/textclassifier/TextClassificationSessionId;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lgrb;->a:Lcom/google/android/apps/miphone/aiai/textclassifier/service/QAiaiTextClassifierService;

    .line 5
    .line 6
    iput-object p2, p0, Lgrb;->b:Landroid/view/textclassifier/TextClassificationSessionId;

    .line 7
    .line 8
    return-void
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    sget-object v0, Lcom/google/android/apps/miphone/aiai/textclassifier/service/QAiaiTextClassifierService;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Llpe;

    .line 8
    .line 9
    const-string v1, "onDestroyTextClassificationSession"

    .line 10
    .line 11
    const/16 v2, 0x140

    .line 12
    .line 13
    const-string v3, "com/google/android/apps/miphone/aiai/textclassifier/service/QAiaiTextClassifierService"

    .line 14
    .line 15
    const-string v4, "QAiaiTextClassifierService.java"

    .line 16
    .line 17
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Llpe;

    .line 22
    .line 23
    iget-object v1, p0, Lgrb;->b:Landroid/view/textclassifier/TextClassificationSessionId;

    .line 24
    .line 25
    const-string v2, "onDestroyTextClassificationSession = %s"

    .line 26
    .line 27
    invoke-interface {v0, v2, v1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    iget-object p0, p0, Lgrb;->a:Lcom/google/android/apps/miphone/aiai/textclassifier/service/QAiaiTextClassifierService;

    .line 31
    .line 32
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/textclassifier/service/QAiaiTextClassifierService;->b:Lnco;

    .line 33
    .line 34
    invoke-interface {p0}, Lnco;->a()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    check-cast p0, Lgnv;

    .line 39
    .line 40
    invoke-interface {p0, v1}, Lgnv;->n(Landroid/view/textclassifier/TextClassificationSessionId;)V

    .line 41
    .line 42
    .line 43
    return-void
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method
