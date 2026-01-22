.class public interface abstract Lb/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/IInterface;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb/b$b;,
        Lb/b$a;
    }
.end annotation


# static fields
.field public static final b:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    const-string v0, "android$support$customtabs$ICustomTabsService"

    const/16 v1, 0x24

    const/16 v2, 0x2e

    invoke-virtual {v0, v1, v2}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lb/b;->b:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public abstract A(Lb/a;Ljava/lang/String;Landroid/os/Bundle;)I
.end method

.method public abstract C0(Lb/a;Landroid/net/Uri;)Z
.end method

.method public abstract L0(Lb/a;Landroid/os/Bundle;)Z
.end method

.method public abstract R0(Lb/a;ILandroid/net/Uri;Landroid/os/Bundle;)Z
.end method

.method public abstract T0(Lb/a;Landroid/os/Bundle;)Z
.end method

.method public abstract X0(Lb/a;Landroid/os/Bundle;)Z
.end method

.method public abstract g0(Lb/a;Landroid/net/Uri;Landroid/os/Bundle;Ljava/util/List;)Z
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lb/a;",
            "Landroid/net/Uri;",
            "Landroid/os/Bundle;",
            "Ljava/util/List<",
            "Landroid/os/Bundle;",
            ">;)Z"
        }
    .end annotation
.end method

.method public abstract s0(J)Z
.end method

.method public abstract t(Lb/a;Landroid/net/Uri;Landroid/os/Bundle;)Z
.end method

.method public abstract u0(Lb/a;)Z
.end method

.method public abstract x0(Lb/a;Landroid/os/IBinder;Landroid/os/Bundle;)Z
.end method
