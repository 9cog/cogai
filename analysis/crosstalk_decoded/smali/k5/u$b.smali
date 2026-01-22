.class final enum Lk5/u$b;
.super Lk5/u;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lk5/u;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4010
    name = null
.end annotation


# direct methods
.method constructor <init>(Ljava/lang/String;I)V
    .locals 1

    const/4 v0, 0x0

    invoke-direct {p0, p1, p2, v0}, Lk5/u;-><init>(Ljava/lang/String;ILk5/u$a;)V

    return-void
.end method


# virtual methods
.method public g(Ls5/a;)Ljava/lang/Number;
    .locals 1

    new-instance v0, Lm5/g;

    invoke-virtual {p1}, Ls5/a;->O()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Lm5/g;-><init>(Ljava/lang/String;)V

    return-object v0
.end method
