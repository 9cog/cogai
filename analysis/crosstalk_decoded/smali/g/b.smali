.class public Lg/b;
.super Lg/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lg/b$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lg/a<",
        "Ljava/lang/String;",
        "Ljava/util/List<",
        "Landroid/net/Uri;",
        ">;>;"
    }
.end annotation


# static fields
.field public static final a:Lg/b$a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lg/b$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lg/b$a;-><init>(Lkotlin/jvm/internal/g;)V

    sput-object v0, Lg/b;->a:Lg/b$a;

    return-void
.end method
