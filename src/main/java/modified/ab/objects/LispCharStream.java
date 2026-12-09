package modified.ab.objects;
/*
 *   Masahito Henmi
 *   This file is licensed under the same terms as "Armed Bear Common Lisp (ABCL)".

Armed Bear Common Lisp is distributed under the GNU General Public
License with a classpath exception (see "Classpath Exception" below).

A copy of GNU General Public License (GPLv2) is included in this
distribution, in <file:COPYING>.

We have modified our GPLv2 license section 13 to read:

     13. Linking this library statically or dynamically with other
     modules is making a combined work based on this library. Thus, the
     terms and conditions of the GNU General Public License cover the
     whole combination.

     The following paragraph details the "classpath exception" which ABCL
     allows as an exception to the statement about linking libraries.

     As a special exception, the copyright holders of this software give
     you permission to link this software with independent modules to
     produce an executable, regardless of the license terms of these
     independent modules, and to copy and distribute the resulting
     executable under terms of your choice, provided that you also meet,
     for each linked independent module, the terms and conditions of the
     license of that module. An independent module is a module which is
     not derived from or based on this software. If you modify this
     software, you may extend this exception to your version of the
     software, but you are not obligated to do so. If you do not wish to
     do so, delete this exception statement from your version.

*/

import java.io.IOException;

/**
 * Lisp Reader およびリーダーマクロから利用する文字入力ストリームの公開インターフェイス。
 * 戻り値は文字コード（0..65535）、ストリーム終端（EOF）は -1 を返す。
 *
 * 2026-11-28  LispでReaderを作るため
 */
public interface LispCharStream {
    
    /**
     * 次の1文字を読み込み、ストリームを1文字進める（CL: read-char 相当）。
     *
     * @return 読み込んだ文字（0..65535）、EOF の場合は -1
     * @throws java.io.IOException
     */
    int readChar() throws IOException;

    /**
     * ストリームを進めずに次の1文字を先読みする（CL: peek-char 相当）。
     *
     * @return 先読みした文字（0..65535）、EOF の場合は -1
     * @throws java.io.IOException
     */
    int peekChar() throws IOException;

    /**
     * 読んだ1文字を戻す（CL: unread-char 相当）。EOF（-1）は戻さない。
     * 絵文字などのサロゲートペアを先読みするために、続けて2つまで戻せる（2026-11-28 peek-char のため）。
     *
     * @param c 戻す文字（直前に readChar で読んだもの）
     * @throws java.io.IOException
     */
    void unreadChar(int c) throws IOException;

    /**
     * 空白文字（現在の ReadTable の構文属性に基づく）を読み飛ばし、
     * 最初の非空白文字を消費せずに返す（CL: (peek-char t ...) 相当）。
     * @return 
     * @throws java.io.IOException
     */
    int peekNonWhitespaceChar() throws IOException;



    /**
     * 現在の読み込み位置（1始まりの行番号）。位置情報を持たない場合は -1。
     * @return 
     */
    default int lineNumber() {
        return -1;
    }

    /**
     * 現在の読み込み位置（1始まりの列番号）。位置情報を持たない場合は -1。
     * @return 
     */
    default int columnNumber() {
        return -1;
    }


}
