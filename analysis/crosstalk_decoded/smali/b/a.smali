.class public interface abstract Lb/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/IInterface;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb/a$b;,
        Lb/a$a;
    }
.end annotation


# static fields
.field public static final a:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    const-string v0, "android$support$customtabs$ICustomTabsCallback"

    const/16 v1, 0x24

    const/16 v2, 0x2e

    invoke-virtual {v0, v1, v2}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lb/a;->a:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public abstract A1(ILandroid/net/Uri;ZLandroid/os/Bundle;)V
.end method

.method public abstract E0(IILandroid/os/Bundle;)V
.end method

.method public abstract H(IIIIILandroid/os/Bundle;)V
.end method

.method public abstract Q0(Ljava/lang/String;Landroid/os/Bundle;)V
.end method

.method public abstract Y0(Landroid/os/Bundle;)V
.end method

.method public abstract Z(Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;
.end method

.method public abstract e1(ILandroid/os/Bundle;)V
.end method

.method public abstract t0(Landroid/os/Bundle;)V
.end method

.method public abstract u1(Ljava/lang/String;Landroid/os/Bundle;)V
.end method

.method public abstract w0(Landroid/os/Bundle;)V
.end method

.method public abstract y1(Landroid/os/Bundle;)V
.end method
