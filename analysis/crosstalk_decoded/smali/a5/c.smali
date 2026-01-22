.class final La5/c;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final a:Ly4/b;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const-string v0, ", "

    invoke-static {v0}, Ly4/b;->a(Ljava/lang/String;)Ly4/b;

    move-result-object v0

    const-string v1, "null"

    invoke-virtual {v0, v1}, Ly4/b;->b(Ljava/lang/String;)Ly4/b;

    move-result-object v0

    sput-object v0, La5/c;->a:Ly4/b;

    return-void
.end method

.method static a(Ljava/lang/reflect/Type;)Ljava/lang/String;
    .locals 1

    instance-of v0, p0, Ljava/lang/Class;

    if-eqz v0, :cond_0

    check-cast p0, Ljava/lang/Class;

    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p0

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    :goto_0
    return-object p0
.end method
